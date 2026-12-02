from pathlib import Path
import re

root = Path('src/users')
names = {'User': 'ASHUser', 'Donor': 'ASHDonor', 'Recipient': 'ASHRecipient',
         'UserManager': 'ASHUserManager', 'RegisterUserForm': 'ASHRegisterUserGUI',
         'ManageUsersForm': 'ASHManageUsersGUI'}
for old, new in names.items():
    p = root / (old + '.java')
    source = p.read_text(encoding='utf-8')
    source = re.sub(r'\b(' + '|'.join(names) + r')\b', lambda m: names[m[0]], source)
    # Role labels are data, so keep their original values after renaming Java types.
    source = source.replace('"ASHDonor"', '"Donor"').replace('"ASHRecipient"', '"Recipient"')
    source = re.sub(r'/\*.*?\*/\s*', '', source, count=1, flags=re.S)
    source = '/**\n * FoodSaver user registration and profile management.\n * @author ASH\n */\n' + source
    source = source.replace('@author hteto', '@author ASH')
    (root / (new + '.java')).write_text(source, encoding='utf-8')
    p.unlink()
    form = root / (old + '.form')
    if form.exists():
        form.rename(root / (new + '.form'))

p = Path('src/main/MainMenuForm.java')
s = p.read_text(encoding='utf-8').replace('users.RegisterUserForm', 'users.ASHRegisterUserGUI')
s = '/**\n * Group landing screen; ASH updated the users navigation link.\n * @author ASH\n */\n' + s
p.write_text(s, encoding='utf-8')

# Keep the three domain classes concrete: all can be constructed and explained.
p = root / 'ASHUser.java'
s = p.read_text(encoding='utf-8').replace('import java.io.Serializable;\n', '')
s = s.replace('implements Serializable', 'implements ASHUserProfile')
s = s.replace('    private static final long serialVersionUID = 1L;\n', '')
s = s.replace('//data members filds for user info', '// Private fields hide the profile data; callers use getters and setters.')
s = s.replace('//constructor', '// The constructor gives each new object its own starting values.')
s = s.replace('//getter and setter', '// Getters read one field; setters update that field on this object.')
s = s.replace('    public void updateContactDetail', '    @Override\n    public void updateContactDetail')
s = s.replace('    public String getDetails()', '    @Override\n    public String getDetails()')
pos = s.rfind('}')
s = s[:pos] + '''    // A base user has a general role; subclasses override this method.
    @Override
    public String getRole() {
        return "User";
    }

    // Object.toString() now returns useful profile information for every subtype.
    @Override
    public String toString() {
        // Dynamic dispatch calls a donor's or recipient's getDetails() at runtime.
        return getDetails();
    }
''' + s[pos:]
s = s.replace('        this.', '        // Store the supplied value in this object.\n        this.')
s = re.sub(r'(        return (userID|name|phone|email);)', r'        // Return this private field to the caller.\n\1', s)
p.write_text(s, encoding='utf-8')

for name,role in [('ASHDonor','Donor'),('ASHRecipient','Recipient')]:
    p = root / (name+'.java')
    s = p.read_text(encoding='utf-8').replace('    private static final long serialVersionUID = 1L;\n', '')
    s = s.replace('        super(', '        // Initialise the shared fields using the superclass constructor.\n        super(')
    s = s.replace('    @Override', '    // Override the inherited method to include details specific to this role.\n    @Override')
    extra = '''
    // The table calls this method through an ASHUser reference (polymorphism).
    @Override
    public String getRole() {
        return "ROLE";
    }

    // Return the complete details when this object is displayed as text.
    @Override
    public String toString() {
        return getDetails();
    }
'''.replace('ROLE',role)
    if name == 'ASHDonor':
        extra += '''
    // Allow the collection address to be changed without exposing the field.
    public void setCollectionAddress(String collectionAddress) {
        this.collectionAddress = collectionAddress;
    }

    // Allow the donor to revise their pickup instructions.
    public void setCollectionInstructions(String collectionInstructions) {
        this.collectionInstructions = collectionInstructions;
    }
'''
    pos=s.rfind('}')
    s=s[:pos]+extra+s[pos:]
    s=s.replace('        this.', '        // Save the value in this profile.\n        this.')
    p.write_text(s, encoding='utf-8')

# Form code stays paired with its original .form; additions sit outside guarded blocks.
for name in ['ASHRegisterUserGUI','ASHManageUsersGUI']:
    p=root/(name+'.java')
    s=p.read_text(encoding='utf-8')
    s=s.replace('this(new ASHUserManager());','this(ASHUserManager.getSharedInstance());')
    s=s.replace('        initComponents();', '        // NetBeans creates the existing components and layout.\n        initComponents();\n        setLocationRelativeTo(null); // Centre this screen for consistent navigation.')
    # The project starts at FoodSaverApp; individual forms do not need separate mains.
    start=s.index('    /**\n     * @param args')
    end=s.index('    // Variables declaration',start)
    s=s[:start]+s[end:]
    s=re.sub(r'    private static final java.util.logging.Logger logger = .*?;\n', '', s)
    s=s.replace('    //keey the manager that his form uses to access userList', '    // Share one manager so both forms work with the same ArrayList.')
    s=s.replace('//Constuctor : use the shared manager when opening this from the main menu', '// Open this screen with the application-wide manager.')
    s=s.replace('//use the manager passes in by another form', '// Accept the same manager when navigating from another user screen.')
    s=s.replace('    //\n    private void updateUserPanels()', '    // Show only the fields needed for the selected role.\n    private void updateUserPanels()')
    s=s.replace('        String name = nameTF.getText().trim();', '        // Read input and remove accidental spaces at the beginning and end.\n        String name = nameTF.getText().trim();')
    s=s.replace('        if (name.isEmpty()', '        // Stop before changing any objects if required input is missing.\n        if (name.isEmpty()')
    s=s.replace('        ASHUser user;', '        // One superclass reference can hold either subclass object.\n        ASHUser user;')
    s=s.replace('        userManager.addUser(user);', '        // Add the complete donor or recipient object to the shared ArrayList.\n        userManager.addUser(user);')
    s=s.replace('        if (!userManager.saveUsers())', '        // Saving returns false after a handled IOException; do not claim success.\n        if (!userManager.saveUsers())')
    s=s.replace('        int row = usersTable.getSelectedRow();', '        // Use the selected row to find the stored ID, rather than a list index.\n        int row = usersTable.getSelectedRow();')
    s=s.replace('        int modelRow =', '        // Convert the visible row in case the table is sorted later.\n        int modelRow =')
    s=s.replace('        this.dispose();', '        this.dispose(); // Close this window after opening its destination.')
    s=s.replace('        editingUser = user;', '        editingUser = user; // Keep the actual list object for the Update button.')
    s=s.replace('        userTypeComboBox.setEnabled(false);', '        updateBtn.setEnabled(true); // Editing is now available.\n        userTypeComboBox.setEnabled(false);')
    s=s.replace('        updateUserPanels(); //to define the selected userType', '        updateBtn.setEnabled(false); // Select an existing profile before updating.\n        updateUserPanels(); // Show the fields for the selected role.')
    s=s.replace('       System.out.println("Clear clicked");', '        // In edit mode, Clear restores the saved object values; otherwise it empties input.')
    s=s.replace('    //private void initComponents() {\n      //  throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody\n    //}\n', '')
    # Show I/O problems within the GUI; block mutation after a failed initial load.
    marker='        setLocationRelativeTo(null); // Centre this screen for consistent navigation.'
    safety='''
        if (!userManager.getLastError().isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, userManager.getLastError());
        }
'''
    s=s.replace(marker,marker+safety)
    if name=='ASHRegisterUserGUI':
        s=s.replace('        updateBtn.setEnabled(false); // Select', '        registerBtn.setEnabled(userManager.isDataLoaded());\n        updateBtn.setEnabled(false); // Select')
        s=s.replace('        new ASHManageUsersGUI(userManager).setVisible(true); //can see anew profile', '        javax.swing.JOptionPane.showMessageDialog(this, "Profile added and saved to ash-users.txt.");\n        new ASHManageUsersGUI(userManager).setVisible(true); // Display the new profile.')
        s=s.replace('        new ASHManageUsersGUI(userManager).setVisible(true);\n        dispose();', '        javax.swing.JOptionPane.showMessageDialog(this, "Profile updated and saved to ash-users.txt.");\n        new ASHManageUsersGUI(userManager).setVisible(true);\n        dispose();')
    else:
        s=s.replace('        displayUsers();\n    }', '''        usersTable.setColumnSelectionAllowed(false); // Select a whole profile row.
        usersTable.setRowSelectionAllowed(true);
        usersTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        registerNewBtn.setEnabled(userManager.isDataLoaded());
        editBtn.setEnabled(userManager.isDataLoaded());
        deleteBtn.setEnabled(userManager.isDataLoaded());
        searchTF.setToolTipText("Leave blank and press Search to display all users.");
        displayUsers();
    }''',1)
        a=s.index('    private void displayUsers()')
        b=s.index('    /**',a)
        s=s[:a]+'''    // Display and search both use this method, avoiding duplicate table code.
    private void displayUsers() {
        javax.swing.table.DefaultTableModel model =
                (javax.swing.table.DefaultTableModel) usersTable.getModel();
        model.setRowCount(0); // Clear old rows so repeated searches do not duplicate them.
        // A blank search returns every object; otherwise match part of an ID or name.
        for (ASHUser user : userManager.searchUsers(searchTF.getText())) {
            // Interface reference: the implementing object's method is selected at runtime.
            ASHUserProfile profile = user;
            model.addRow(new Object[] {
                user.getUserID(), user.getName(), profile.getRole(),
                user.getPhone(), user.getEmail()
            });
        }
    }

'''+s[b:]
        s=s.replace('            userManager.deleteUser(userID);', '            // Remove the matching object with an Iterator, as in the lecture notes.\n            userManager.deleteUser(userID);')
        s=s.replace('                return;\n            }\n        }\n    }//GEN-LAST:event_deleteBtn', '                return;\n            }\n            javax.swing.JOptionPane.showMessageDialog(this, "Profile deleted and file saved.");\n        }\n    }//GEN-LAST:event_deleteBtn')
    p.write_text(s,encoding='utf-8')

# The installed compiler is Java 25; the project previously requested unavailable Java 26.
p=Path('nbproject/project.properties')
s=p.read_text().replace('javac.source=26','javac.source=25').replace('javac.target=26','javac.target=25')
p.write_text(s)

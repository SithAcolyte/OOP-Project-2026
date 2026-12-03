from pathlib import Path
import html
import zipfile

out=Path('output/ash')
renames=[('User.java','User_ash.java'),('Donor.java','Donor_ash.java'),
         ('Recipient.java','Recipient_ash.java'),('UserManager.java','UserManager_ash.java'),
         ('RegisterUserForm.java + .form','RegisterUserGUI_ash.java + .form'),
         ('ManageUsersForm.java + .form','ManageUsersGUI_ash.java + .form'),
         ('New interface','UserProfile_ash.java')]
gaps=[
 ('Custom interface','Missing; Serializable was a Java marker interface, not a shared domain-method contract.',
  'UserProfile_ash declares getDetails(), getRole() and updateContactDetail(). User_ash implements it; subclasses inherit that contract.'),
 ('Inheritance and polymorphism','Already present: Donor and Recipient extended User and overrode getDetails(). The GUI did not demonstrate those calls.',
  'Retained the hierarchy. The table calls getRole() through UserProfile_ash; double-click details calls the overridden getDetails().'),
 ('Three complete domain classes','User, Donor and Recipient existed; toString() overrides and individual donor setters were missing.',
  'User_ash, Donor_ash and Recipient_ash are concrete classes with private fields, constructors, accessors, toString() and domain methods. Shared accessors are inherited.'),
 ('ArrayList CRUD','Already present, including GUI search; search logic was inside the GUI.',
  'UserManager_ash owns ArrayList<User_ash>, validates duplicate IDs, provides searchUsers(), and deletes using Iterator.remove(). Blank Search displays all.'),
 ('File handling','Existing .txt file contained binary serialised objects, unlike the supplied text-file lesson.',
  'FileReader/BufferedReader and FileWriter/BufferedWriter read/write ash-users.txt with try-catch and explicit close in finally. Multiline instructions and separators round-trip safely.'),
 ('Existing saved profiles','Renaming serialised Java classes would break direct loading of the old binary file.',
  'Converted the four original profiles once, compared complete details, and left foodsaver-users.txt unchanged. New code uses ash-users.txt.'),
 ('Navigation and state','Two input screens and Home links existed. Reopening from Home constructed another manager.',
  'A shared manager keeps the list consistent across navigation. MainMenuForm opens RegisterUserGUI_ash; main.FoodSaverApp remains the project launcher.'),
 ('GUI features and input','Registration, editing, search and deletion were already implemented.',
  'Kept those features and added full-detail display. Registration accepts profile input; management accepts search input and selections. No new layout is required.'),
 ('NetBeans forms and naming','The first revision used an ASH prefix; the requested convention now uses an _ash suffix.',
  'Renamed both Java/.form pairs together, kept every existing GUI variable name, and preserved generated layout and form metadata.'),
 ('Build configuration','Project requested Java 26; the installed JDK is 25.',
  'Set javac.source and javac.target to 25. Compiled all project sources successfully with JDK 25.'),
]
talk=[
 ('0:00–0:20 · Purpose and flow',
  'My section manages FoodSaver donors and recipients. The group project starts from FoodSaverApp, which opens the main menu. Users & Donations opens my registration screen. From there I can register a profile, manage existing profiles, or return Home.'),
 ('0:20–0:45 · Classes and inheritance',
  'I have three concrete domain classes: User_ash, Donor_ash and Recipient_ash. User_ash keeps the shared ID and contact fields private. The two subclasses extend it and call super in their constructors. Donors add collection addresses and instructions; recipients add a preferred collection method. Getters and setters control access to those fields.'),
 ('0:45–1:10 · Interface and polymorphism',
  'UserProfile_ash is the shared contract. It declares methods for details, role and contact updates. User_ash implements it, and the subclasses override the methods that differ. In the table, I call getRole through an interface reference. Double-clicking a row calls getDetails. Java chooses the donor or recipient version at runtime: that is polymorphism.'),
 ('1:10–1:35 · ArrayList and GUI operations',
  'UserManager_ash stores both kinds of profile in an ArrayList of User_ash objects. Register adds an object. Manage Users displays the list, and Search matches part of a name or ID. Clearing Search displays everyone. Edit opens the selected object for updating. Delete uses an Iterator to safely remove the selected object.'),
 ('1:35–2:00 · Files and demonstration',
  'After adding, updating or deleting, I save the list as text using FileWriter and BufferedWriter. On startup, FileReader and BufferedReader rebuild the correct objects. Try-catch handles file errors, and finally closes the streams. I can demonstrate registering a donor, searching, editing, deleting, returning Home, and reopening the application to show persistence.'),
]
parts=['''<!doctype html><html lang="en"><meta charset="utf-8">
<title>ASH FoodSaver submission guide and complete source</title>
<style>body{font:16px/1.6 system-ui,sans-serif;max-width:1120px;margin:40px auto;padding:0 24px;color:#18302d}h1,h2,h3{line-height:1.2;color:#17654d}table{border-collapse:collapse;width:100%;margin:24px 0}th,td{border:1px solid #cbd9d2;padding:12px;text-align:left;vertical-align:top}th{background:#edf5ef}pre{background:#f4f6f5;padding:20px;overflow:auto;font:13px/1.5 Consolas,monospace;white-space:pre}code{font-family:Consolas,monospace}a{color:#17654d}.note{border-left:4px solid #39836a;padding:12px 20px;background:#edf5ef}@media print{body{max-width:none}pre{white-space:pre-wrap;overflow-wrap:anywhere}h2{break-before:page}tr{break-inside:avoid}}</style>
<h1>ASH FoodSaver submission guide</h1>
<p>Updated individual section: <code>users</code>. Updated 3 December 2026.</p>
<p>This guide contains the gap analysis, exact rename list, two-minute presentation script and complete Java source, including NetBeans-generated code. Changes have already been applied in the workspace.</p>
<p class="note">Validation: all project Java sources compiled with JDK 25. The regression test passed 48 checks, including actual Swing Add, Search, Edit, Update, Delete and Home handlers. Both original .form files and every existing component variable name were preserved. All four original saved profiles were verified after conversion. A later additional profile was preserved too.</p>
<h2>1. Gap analysis</h2><table><tr><th>Requirement</th><th>Original state</th><th>Implemented result</th></tr>''']
for row in gaps:
 parts.append('<tr>'+''.join('<td>'+html.escape(x)+'</td>' for x in row)+'</tr>')
parts.append('</table><h2>2. Exact rename list</h2><p>All these files stay in the <code>users</code> package. The old names have already been replaced here; do not keep duplicate copies in Source Packages.</p><table><tr><th>Original</th><th>Current name</th></tr>')
for row in renames:
 parts.append('<tr>'+''.join('<td><code>'+html.escape(x)+'</code></td>' for x in row)+'</tr>')
parts.append('''</table><p><code>main.MainMenuForm</code> keeps its group name and now opens <code>users.RegisterUserGUI_ash</code>. <code>main.FoodSaverApp</code> remains the configured entry point. The other group sections retain their names and source code.</p>
<h3>NetBeans steps</h3><ol><li>Refresh or reopen the existing FoodSaver project. The renames are already done on disk.</li><li>Check Source Packages → users: open RegisterUserGUI_ash and ManageUsersGUI_ash in Design view. Each .java file must remain beside its matching .form file.</li><li>Set the Java platform to your installed JDK 25 if necessary. Project Properties → Run → Main Class remains main.FoodSaverApp.</li><li>Use Clean and Build to remove compiled classes with old names, then Run Project.</li></ol>
<p>If applying these changes to another copy, use Refactor → Rename on each class and verify that NetBeans renames its .form partner and references. Then replace the complete source from this guide. Keep component identifiers such as nameTF, searchTF, usersTable and registerBtn exactly as supplied.</p>
<h3>Data and errors</h3><p><code>ash-users.txt</code> is the new human-readable file in the application working directory. Its first line is ASH-USERS-1; each subsequent line has role, ID, name, phone, email and two role-specific fields separated by |. Percent, | and line breaks are escaped with simple String replacements. The old binary <code>foodsaver-users.txt</code> is retained as a backup and is not read by the new application.</p>
<p>Save errors are shown in the GUI; changes remain in the shared in-memory list. A damaged existing input file blocks saving and mutation so it cannot be silently replaced with an empty list. Fix the file and restart to reload it. Like the basic lecture example, writing replaces the destination directly; it is not a transactional backup system.</p>
<h3>Lecture alignment</h3><ul><li>Demo_file_IO.pdf, pages 3–17: explicit File, writer/reader, buffered stream, write/readLine, close and IOException handling. The implementation adds finally to ensure closure even after an error and corrects the slide's readLine/close typos.</li><li>Inheritance.pdf, pages 5–22: private fields, constructors, getters/setters, extends and super.</li><li>Interfaces.pdf, pages 5–9: public method declarations ending in semicolons and implements. Interface methods here are ordinary abstract declarations; they are not final methods.</li><li>Iterator.pdf, pages 4–6: hasNext(), next() and remove() on an ArrayList.</li><li>Design_Patterns.pdf: static shared instance and the simple singleton pattern.</li><li>OOP Concepts.pdf: classes, objects, encapsulation, comments and constructors.</li></ul><p>The _ash suffix naming rule comes from your latest request. JDBC was supplied as reference material; your listed rubric requires file handling and does not require adding a database. The test harness uses reflection and temporary-file helpers only for verification; those are not part of the application design you need to present.</p>
<h3>Scope and limits</h3><p>There are two existing input forms: registration/editing, and management with search input and row selection. Your section supports registration, search/display, editing, deletion and detailed profile viewing. This implementation addresses your supplied checklist; it is not a promise of a particular mark. Other group sections were compiled for integration, not reviewed against the full rubric. NetBeans Design view itself was not opened; form XML and generated layout were checked directly.</p>
<h2>3. Two-minute presentation guide</h2>''')
for heading,paragraph in talk:
 parts.append('<h3>'+html.escape(heading)+'</h3><p>'+html.escape(paragraph)+'</p>')
parts.append('''<h3>Live demonstration order</h3><ol><li>Run FoodSaverApp → Users &amp; Donations.</li><li>Register a donor, then a recipient. Point out the different input panels.</li><li>Search by part of a name. Clear the query and press Search to display everyone.</li><li>Double-click a row to show its subclass-specific details.</li><li>Select a row → Edit Selected → change a contact field → Update.</li><li>Select a demonstration profile → Delete Selected → confirm.</li><li>Use Home, reopen the section, then restart the app to demonstrate saved data.</li></ol>
<h2>4. Complete Java files</h2><p>Every file below is included in full, with no omitted layout code or placeholders. Generated layout blocks are preserved so NetBeans can still manage them; explanatory comments focus on the authored logic.</p>''')
files=sorted(Path('src/users').glob('*.java'))+[Path('src/main/MainMenuForm.java'),Path('test/users/UserManagerTest_ash.java')]
for p in files:
 parts.append('<h3>'+html.escape(p.as_posix())+'</h3><pre><code>'+html.escape(p.read_text(encoding='utf-8'))+'</code></pre>')
parts.append('<h2>5. Existing launcher (unchanged, included for context)</h2><pre><code>'+html.escape(Path('src/main/FoodSaverApp.java').read_text())+'</code></pre>')
parts.append('</html>')
(out/'ASH-submission-guide.html').write_text('\n'.join(parts),encoding='utf-8')

# Include the full project source and public build configuration for a usable copy.
files=list(Path('src').rglob('*.java'))+list(Path('src').rglob('*.form'))
files+=list(Path('nbproject').glob('*.*'))
files += [Path('build.xml'),Path('manifest.mf'),Path('ash-users.txt'),Path('food_listings.txt'),Path('test/users/UserManagerTest_ash.java'),out/'ASH-submission-guide.html']
with zipfile.ZipFile(out/'ASH-updated-project-source.zip','w',zipfile.ZIP_DEFLATED) as z:
 for p in files:
  z.write(p,p.as_posix())
print('Created complete HTML guide and project source ZIP.')

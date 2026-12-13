# LibraryManager
A README.md in the root with: project title and your name/section, a short description of the
features, how to run it, a screenshot of the running app (docs/screenshot.png), your UML
class diagram (docs/uml.png, hand-drawn photo or digital), and a reflection (about 300 words,
written by you: what was hardest, what you learned, and where you used each OOP principle).

LibaryManager
Lyle Jerard L. Igot
G7 OOP1

Library Manager, first of all you have to input a book with a year, id,author and genre. After that you can add it after adding it, it heads straight to the bottom it will show the status if its available or borrowed by the person, there is a search bar where you can find a book, on the right side is the borrow/return, delete and details section the borrow/return is where you borrow but it you have to select a row of book first and if you borrow it will ask your name and in order to return you have to click the book that you borrowed for that to return, there is also the delete button where it deletes the book with all the details, and of course the details button where it shows a UI all the details of the book.


DIAGRAM
<img width="1266" height="962" alt="image" src="https://github.com/user-attachments/assets/44a4e18a-b163-4e99-9628-35224751938d" />
my first try on the diagram is shit but i used ai to improve my diagram sir to make it more formal and not dirty


OUTPUT
<img width="828" height="485" alt="image" src="https://github.com/user-attachments/assets/1330929e-2212-44ec-b2fe-e1547a4c5fe6" />

To start off on my short journey building this system, first of all it's confusing understanding on how the GUI/UI works as I watched a video on youtube i understood it but just a little bit, after that I started to visualize on how my system works and i did a digital diagram about how to start, the process and the end. The hardest part of this project was connecting the GUI to the rest of the program, I ran into a lot of errors on the Mainframe because it tried to acces on the ItemFormPanel that were private, I used getTitleInput() and onAdd() to fix the situation, also arranging the layout its so hardddd like i cant even arrange the width and height on each search bar and how the layout is so much challenging. I learned how to use ActionListener, JTable, and JOptionPane its quite fun actually since it shows UI when we input something.I applied encapsulation by making fields private in classes such as Book and LibraryItem, and providing getters and setters that validate values. For example, the year must be between 1450 and the current year.I used inheritance by having Book and Magazine extend LibraryItem, so they share the ID, title, and year. MainFrame and ItemFormPanel also extend Swing classes.Abstraction appears in the abstract LibraryItem class, which declares getDetails() without implementing it, and in the Borrowable interface, which defines what a borrowable item can do.
Finally, I used polymorphism when Book and Magazine each provided their own version of getDetails(). MainFrame can call item.getDetails() on a LibraryItem, and Java runs the version that matches the actual object.Overall, this project humbled me on how hard it is, I am really not good on software stuff but I did my best to understand and find a way to have fun making it, and i apologize cuz i asked ai to help me understand on some stuff that are confusing to me sir i hope this project is good enough for you to satisfy sir even though its shit but atleast i made it on my own :D thank you sir, merry christmas and happy new year!!!! (3.0 lang sir pls <3)

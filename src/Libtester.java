public class Libtester {
    public static void main(){
        Librarybook book1 = new Librarybook();
        System.out.println(" Book number 1:  ");
        book1.setBooktitle("sora");
        book1.setAuthor("Ruhsora Pardayeva");
        book1.setPages(560);
        System.out.println("Book title: "+ book1.getBookTitle());
        System.out.println("Book Author: "+book1.getAuthor());
        System.out.println("number of pages: "+ book1.getPages());
        System.out.println("Is it thick : "+ book1.isThick());

        System.out.println("\n Book number 2:  ");
        Librarybook book2 = new Librarybook();
        book2.setBooktitle("Gullivarning sayohatlari");
        book2.setAuthor("Jonathan swift");
        book2.setPages(-600);
        System.out.println("Book title: "+ book2.getBookTitle());
        System.out.println("Book Author: "+book2.getAuthor());
        System.out.println("number of pages: "+ book2.getPages());
        System.out.println("Is it thick : "+ book2.isThick());
    }
}

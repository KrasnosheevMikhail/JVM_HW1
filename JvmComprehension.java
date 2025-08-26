
public class JvmComprehension {

    public static void main(String[] args) {
        int i = 1;                      // 1 В Stack memory появляется Frame метода main.
                                        // В нем сохраняется значение int i = 1.
                                        // В Metaspace ClassLoader подгружает класс JvmComprehension.class

        Object o = new Object();        // 2 В Stack memory(Frame класса main) появляется ссылка "o".
                                        // В heap выделяется память для Object.

        Integer ii = 2;                 // 3 В фрейм появляется ссылка ii, в heap появляется объект типа Integer "2",
                                        // ClassLoader подгружает класс java.lang.Integer в Metaspase.

        printAll(o, i, ii);             // 4 В Stack memory появляется Frame метода printAll.
                                        // В нем появляюся ссылки на объекты o и ii, копия значения i = 1.
                                        // После завершения метода переменная uselessVar попадет в список объектов
                                        // для удаления мусоросборщиком.

        System.out.println("finished"); // 7 В Stack memory появляется Frame метода out.println
                                        // и записывается ссылка на объект типа String ("finished").
                                        // В heap выделяется память для "finished".

    }

    private static void printAll(Object o, int i, Integer ii) {
        Integer uselessVar = 700;                   // 5 В фрейме метода printAll появляется ссылка uselessVar,
        // в heap появляется объект типа Integer, хранящий в себе примитив int 700.
        System.out.println(o.toString() + i + ii);  // 6 В Metaspace ClassLoader подгружает System.class
                                                   // и java.lang.String.
        // В Stack memory появляется Frame метода out.println с сылками на объекты o и ii и копия значения i = 1.


    }
}


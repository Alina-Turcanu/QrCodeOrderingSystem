public class ex {


//    The web is built with HTML strings like "<i>Yay</i>"
//    which draws Yay as italic text. In this example, the "i" tag makes <i> and </i> which surround the word "Yay". Given tag and word strings, create the HTML string with tags around the word, e.g. "<i>Yay</i>".
//
//
//    makeTags("i", "Yay") → "<i>Yay</i>"
//    makeTags("i", "Hello") → "<i>Hello</i>"
//    makeTags("cite", "Yay") → "<cite>Yay</cite>"

    public static void main(String[] args) {
        String a = "<<>>";
        String b = "Yay";
        System.out.println(makeTags(a,b));
    }

    public static String makeTags(String tag, String word) {
        int middle=tag.length()/2;
        return tag.substring(0,middle)+word+tag.substring(middle,tag.length());
    }
}

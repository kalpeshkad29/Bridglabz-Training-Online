public class Checker {
    public static void main(String[] args) {
        int code = 5;
        String view;
        String edit;
        String delete;

        if ((code & 1) != 0) {
            view = "Yes";
        }
        else {
            view = "No";
        }
        if ((code & 2) != 0) {
            edit = "Yes";
        }
        else {
            edit = "No";
        }
        if ((code & 4) != 0) {
            delete = "Yes";
        }
        else {
            delete = "No";
        }
        System.out.println("Code " + code + " -> View: " + view + " | Edit: " + edit + " | Delete: " + delete);
    }
}

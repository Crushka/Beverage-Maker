package Classes.Menu;

public class MenuHelper {
    private int sepLen;
    
    public MenuHelper(int sepLen) {
        this.sepLen = sepLen;
    }

    public String stringSeparator() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < sepLen; i++) {
            sb.append("-");
        }

        return sb.toString();
    }
    public String stringSeparator(String name) {
        StringBuilder sb = new StringBuilder();
        int nameLen = name.length();

        int indexNameStart  = (sepLen / 2) - (nameLen / 2);
        int indexNameFinish = (sepLen / 2) + (nameLen / 2);

        if (indexNameStart <= 0) {
            sb.append("-").append(name).append("-");
            return sb.toString();
        }

        for (int i = 0; i < indexNameStart; i++) 
            sb.append("-");
        sb.append(name);
        for (int i = indexNameFinish; i <sepLen; i++)
            sb.append("-");

        return sb.toString();
    }

    public String errorChoice() {
        return "Вы ввели что-то не то!";
    }
}

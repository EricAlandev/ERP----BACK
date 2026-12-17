package boletoGenreator.useCases.helper.Text;

public class TextFunctions {
    
    public static String formatCic(String cic){
        return cic.replace(".", "").replace("/", "").replace("-", "");
    }
}

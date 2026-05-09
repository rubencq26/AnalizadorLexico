import java.util.ArrayList;
import java.util.List;

public class AnalizadorLexico {
    /*
    Gramatica:
    ID una letra seguida de mas letras o numeros
    NUM uno o mas digitos
    OP_ASIG el simbolo =
    PUNTO_COMA EL simbolo;
    ESPACIO Los ignoramos

     */

    enum TipoToken{
        ID, NUM, OP_ASIG, PUNTO_COMA, EOF
    }

    static class Token{
        TipoToken tipo;
        String valor;

        Token(TipoToken tipo, String valor){
            this.tipo = tipo;
            this.valor = valor;
        }

        @Override
        public String toString(){
            return String.format("Token(%s, '%s')", tipo, valor);
        }
    }

    public static List<Token> escanear(String codigo) throws Exception {
        List<Token> tokens = new ArrayList<>();
        int i = 0;
        while(i < codigo.length()){
            char c = codigo.charAt(i);
            if(Character.isWhitespace(c)){
                i++;
                continue;
            }

            if(Character.isLetter(c)){
                StringBuilder sb = new StringBuilder();
                while(i < codigo.length() && Character.isLetterOrDigit(codigo.charAt(i))){
                    sb.append(codigo.charAt(i));
                    i++;
                }
                tokens.add(new Token(TipoToken.ID, sb.toString()));
            }else if(Character.isDigit(c)){
                StringBuilder sb = new StringBuilder();
                while(i < codigo.length() && Character.isDigit(codigo.charAt(i))){
                    sb.append(codigo.charAt(i));
                    i++;
                }
                tokens.add(new Token(TipoToken.NUM, sb.toString()));
            }else if(c == '='){
                tokens.add(new Token(TipoToken.OP_ASIG, "="));
                i++;
            }else if(c == ';'){
                tokens.add(new Token(TipoToken.PUNTO_COMA, ";"));
                i++;

            }else{
                throw new Exception(c + " not expected");
            }


        }
        return tokens;
    }

    public static void main(String[] args) {
        String miCodigo = "posicion =, 100 ;";
        System.out.println("Analizando: " + miCodigo);

        try {
            List<Token> resultado = escanear(miCodigo);
            for (Token t : resultado) {
                System.out.println(t);
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

}

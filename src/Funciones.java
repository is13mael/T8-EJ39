public class Funciones {
    public static String conviertePalabra(int num){
        String numero = String.valueOf(num);
        String resultado = "";

        for(int i = 0; i < numero.length(); i++){
            char palabra = numero.charAt(i);

            switch (palabra) {
                case '0': 
                    resultado += "cero";
                break;
                
                case '1':
                    resultado += "uno";
                break;

                case '2':
                    resultado += "dos";
                break;

                case '3':
                    resultado += "tres";
                break;

                case '4':
                    resultado += "cuatro";
                break;

                case '5':
                    resultado += "cinco";
                break;

                case '6':
                    resultado += "seis";
                break;

                case '7':
                    resultado += "siete";
                break;

                case '8':
                    resultado += "ocho";
                break;

                case '9':
                    resultado += "nueve";
                break;
            }
            //Añadimos coma si no es el ultimo dígito
            if (i < numero.length() - 1) {
                    resultado += ", ";
                }
            }
            return resultado;
        }
    }

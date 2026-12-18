import java.util.ArrayList;
import java.util.List;

/**
 * Valida el balanceo, convierte de notacion infija a postfija
 * (algoritmo shunting-yard) y evalua la expresion postfija.
 * Operadores: + - * / ^ y menos unario. Agrupadores: ( ) [ ] { }.
 */
public class EvaluadorExpresiones {

    public static boolean balanceada(String expresion) {
        PilaVector<Character> pila = new PilaVector<>();
        for (char c : expresion.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                pila.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (pila.isEmpty()) return false;
                char apertura = pila.pop();
                boolean coincide = (apertura == '(' && c == ')')
                        || (apertura == '[' && c == ']')
                        || (apertura == '{' && c == '}');
                if (!coincide) return false;
            }
        }
        return pila.isEmpty();
    }

    private static List<String> tokenizar(String expresion) {
        List<String> tokens = new ArrayList<>();
        int i = 0;
        while (i < expresion.length()) {
            char c = expresion.charAt(i);
            if (Character.isWhitespace(c)) {
                i++;
            } else if (Character.isDigit(c) || c == '.') {
                int inicio = i;
                int puntos = 0;
                while (i < expresion.length()
                        && (Character.isDigit(expresion.charAt(i))
                            || expresion.charAt(i) == '.')) {
                    if (expresion.charAt(i) == '.') puntos++;
                    i++;
                }
                String numero = expresion.substring(inicio, i);
                if (puntos > 1 || numero.equals(".")) {
                    throw new IllegalArgumentException("Numero invalido: " + numero);
                }
                tokens.add(numero);
            } else if ("+-*/^()[]{}".indexOf(c) >= 0) {
                tokens.add(String.valueOf(c));
                i++;
            } else {
                throw new IllegalArgumentException("Token invalido: " + c);
            }
        }
        return tokens;
    }

    private static boolean esNumero(String t) {
        return Character.isDigit(t.charAt(0)) || t.charAt(0) == '.';
    }

    private static boolean esApertura(String t) {
        return t.equals("(") || t.equals("[") || t.equals("{");
    }

    private static boolean esCierre(String t) {
        return t.equals(")") || t.equals("]") || t.equals("}");
    }

    private static int precedencia(String op) {
        switch (op) {
            case "u-": return 3;
            case "^":  return 4;
            case "*": case "/": return 2;
            case "+": case "-": return 1;
            default: return 0;
        }
    }

    private static boolean asociativoDerecha(String op) {
        return op.equals("^") || op.equals("u-");
    }

    public static String infijaAPostfija(String expresion) {
        if (expresion == null || expresion.isBlank()) {
            throw new IllegalArgumentException("La expresion esta vacia");
        }
        if (!balanceada(expresion)) {
            throw new IllegalArgumentException("Parentesis/corchetes no balanceados");
        }
        List<String> salida = new ArrayList<>();
        PilaVector<String> operadores = new PilaVector<>();
        boolean esperaOperando = true;

        for (String token : tokenizar(expresion)) {
            if (esNumero(token)) {
                if (!esperaOperando) {
                    throw new IllegalArgumentException("Falta un operador antes de " + token);
                }
                salida.add(token);
                esperaOperando = false;
            } else if (esApertura(token)) {
                if (!esperaOperando) {
                    throw new IllegalArgumentException("Falta un operador antes de " + token);
                }
                operadores.push(token);
            } else if (esCierre(token)) {
                if (esperaOperando) {
                    throw new IllegalArgumentException("Grupo vacio o operador incompleto");
                }
                while (!operadores.isEmpty() && !esApertura(operadores.peek())) {
                    salida.add(operadores.pop());
                }
                if (operadores.isEmpty()) {
                    throw new IllegalArgumentException("Cierre sin apertura");
                }
                operadores.pop(); // descarta la apertura
                esperaOperando = false;
            } else { // operador
                String op = token;
                if (esperaOperando) {
                    if (op.equals("-")) {
                        op = "u-";
                    } else if (op.equals("+")) {
                        continue; // mas unario: no cambia el valor
                    } else {
                        throw new IllegalArgumentException("Falta un operando antes de " + op);
                    }
                }
                if (op.equals("u-")) {
                    // Operador prefijo: se apila sin extraer, p. ej. 2^-2.
                    operadores.push(op);
                    esperaOperando = true;
                    continue;
                }
                while (!operadores.isEmpty() && !esApertura(operadores.peek())) {
                    String cima = operadores.peek();
                    int pCima = precedencia(cima);
                    int pOp = precedencia(op);
                    if (pCima > pOp || (pCima == pOp && !asociativoDerecha(op))) {
                        salida.add(operadores.pop());
                    } else {
                        break;
                    }
                }
                operadores.push(op);
                esperaOperando = true;
            }
        }
        if (esperaOperando) {
            throw new IllegalArgumentException("La expresion termina en operador");
        }
        while (!operadores.isEmpty()) {
            String op = operadores.pop();
            if (esApertura(op)) {
                throw new IllegalArgumentException("Apertura sin cierre");
            }
            salida.add(op);
        }
        return String.join(" ", salida);
    }

    public static double evaluarPostfija(String postfija) {
        if (postfija == null || postfija.isBlank()) {
            throw new IllegalArgumentException("La expresion esta vacia");
        }
        PilaVector<Double> pila = new PilaVector<>();
        for (String token : postfija.trim().split("\\s+")) {
            if (esNumero(token)) {
                try {
                    pila.push(Double.parseDouble(token));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Numero invalido: " + token);
                }
            } else if (token.equals("u-")) {
                if (pila.isEmpty()) {
                    throw new IllegalArgumentException("Faltan operandos para u-");
                }
                pila.push(-pila.pop());
            } else if ("+-*/^".contains(token) && token.length() == 1) {
                if (pila.size() < 2) {
                    throw new IllegalArgumentException("Faltan operandos para " + token);
                }
                double b = pila.pop();
                double a = pila.pop();
                double r;
                switch (token) {
                    case "+": r = a + b; break;
                    case "-": r = a - b; break;
                    case "*": r = a * b; break;
                    case "/":
                        if (b == 0) throw new ArithmeticException("Division entre cero");
                        r = a / b;
                        break;
                    default:  r = Math.pow(a, b); break; // ^
                }
                if (Double.isNaN(r) || Double.isInfinite(r)) {
                    throw new ArithmeticException("Resultado no definido");
                }
                pila.push(r);
            } else {
                throw new IllegalArgumentException("Token invalido: " + token);
            }
        }
        if (pila.size() != 1) {
            throw new IllegalArgumentException("Expresion postfija mal formada");
        }
        return pila.pop();
    }

    public static double evaluar(String expresionInfija) {
        return evaluarPostfija(infijaAPostfija(expresionInfija));
    }
}

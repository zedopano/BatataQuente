public class Main {
    static Node tail = null;

    static void main(String[] args) {

        Node novoNode = new Node();
        novoNode.umNumero = 1;
        novoNode.proximo = novoNode;
        tail = novoNode;
        Node atual = tail.proximo;
        Node anterior = tail;
        int passes= 3;
        do {
            anterior = atual;
            atual = atual.proximo;
            passes--;
        }
        while (passes>0);
        anterior.proximo = atual.proximo;

        System.out.println("o nó atual é:" + atual.umNumero);
    }
}
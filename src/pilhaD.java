public class pilhaD {
    private No topo = null;


    public void push(int valor){
        No novo = new No();
        novo.setDado(valor);
        novo.setProximo(topo);
        topo = novo;
    }

    public void colsult(){
        No aux = topo;
        if (aux == null){
            System.out.println("vazia");
        }
        while (aux != null){
            System.out.println(aux.getDado());
            aux = aux.getProximo();
        }

    }

    public int pop(){
        if(topo == null){
            System.out.println("pilha vazia");
            return -1;
        } else {
            int valorRemovido = topo.getDado();
            topo = topo.getProximo();
            return valorRemovido;
        }
    }


}

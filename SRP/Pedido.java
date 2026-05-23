public class Pedido {
    private String cliente;
    private String produto;
    private Double valor;

    public Pedido (String cliente, String produto, Double valor){
        this.cliente = cliente;
        this.produto = produto;
        this.valor = valor;
    }

    public String getCliente(){
        return cliente;
    }

    public String getProduto(){
        return produto;
    }

    public Double getValor(){
        return valor;
    }

}
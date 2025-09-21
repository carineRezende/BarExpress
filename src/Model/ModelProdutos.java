package Model;

public class ModelProdutos {

    private int id_prod;
    private String desc_prod;
    private double precoCompra_prod;
    private double precoVenda_prod;
    private int qtdeEstoque_prod;

    public int getIdProd() {return id_prod;}
    public void setIdProd(int id_prod) {this.id_prod = id_prod;}

    public String getDescProd() { return desc_prod; }
    public void setDescProd(String desc_prod) { this.desc_prod = desc_prod; }

    public double getPrecoCompraProd() { return precoCompra_prod; }
    public void setPrecoCompraProd(double precoCompra_prod) { this.precoCompra_prod = precoCompra_prod; }

    public double getPrecoVendaProd() { return precoVenda_prod; }
    public void setPrecoVendaProd(double precoVenda_prod) { this.precoVenda_prod = precoVenda_prod; }

    public int getQtdeEstoqueProd() { return qtdeEstoque_prod; }
    public void setQtdeEstoqueProd(int qtdeEstoque_prod) { this.qtdeEstoque_prod = qtdeEstoque_prod; }

}


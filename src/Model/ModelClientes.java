package Model;


public class ModelClientes {

    private int id_cliente;
    private String nome_cliente;
    private String cpf_cliente;
    private String dataNasc_cliente;
    private String tel_cliente;
    private String email_cliente;
    private String end_cliente;

    public int getIdCliente() {return id_cliente;}
    public void setIdCliente(int id_cliente) { this.id_cliente = id_cliente;}

    public String getNomeCliente() {return nome_cliente;}
    public void setNomeCliente(String nome_cliente) { this.nome_cliente = nome_cliente;}

    public String getCpfCliente() {return cpf_cliente;}
    public void setCpfCliente(String cpf_cliente) { this.cpf_cliente = cpf_cliente;}

    public String getDataNascCliente() {return dataNasc_cliente;}
    public void setDataNascCliente(String dataNasc_cliente) {this.dataNasc_cliente = dataNasc_cliente;}

    public String getTelCliente() {return tel_cliente;}
    public void setTelCliente(String tel_cliente) { this.tel_cliente = tel_cliente;}

    public String getEmailCliente() {return email_cliente;}
    public void setEmailCliente(String email_cliente) { this.email_cliente = email_cliente;}

    public String getEndCliente() {return end_cliente;}
    public void setEndCliente(String end_cliente) {this.end_cliente = end_cliente;}
}

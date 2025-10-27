public class Main {
    public static void main(String[] args) {
        AgendaContatos agendaContatos = new AgendaContatos();

        agendaContatos.adicionarContato("Nome 1", 123456);
        agendaContatos.adicionarContato("Nome 1", 123457);
        agendaContatos.adicionarContato("Nome 2", 123457);
        agendaContatos.adicionarContato("Nome 3", 123458);
        agendaContatos.adicionarContato("Nome 4", 123459);

        agendaContatos.exibirContatos().forEach((nome, telefone) -> System.out.println(new Contato(nome, telefone)));

        System.out.println();

        Contato contato = agendaContatos.pesquisarPorNome("Nome 2");

        System.out.println(contato == null ? "" : contato);

        agendaContatos.removerContato("Nome 4");

        System.out.println();

        agendaContatos.exibirContatos().forEach((nome, telefone) -> System.out.println(new Contato(nome, telefone)));
    }
}

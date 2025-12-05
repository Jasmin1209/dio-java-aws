import br.com.dio.desafio.dominio.BootCamp;
import br.com.dio.desafio.dominio.Curso;
import br.com.dio.desafio.dominio.Dev;
import br.com.dio.desafio.dominio.Mentoria;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Curso curso = new Curso();
        curso.setTitulo("Curso Java");
        curso.setDescricao("descrição ");
        curso.setCargaHoraria(8);

        Mentoria mentoria = new Mentoria();
        mentoria.setData(LocalDate.now());
        mentoria.setTitulo("Mentoria de Java");
        mentoria.setDescricao("descriçao");

        BootCamp bootCamp = new BootCamp();
        bootCamp.setNome("Bootcamp java Developer");
        bootCamp.setDescricao("descrição");
        bootCamp.getConteudos().add(curso);
        bootCamp.getConteudos().add(mentoria);

        Dev devJasmin = new Dev();
        devJasmin.setNome("Jasmin");
        devJasmin.inscrever(bootCamp);
        System.out.println("Conteúdos Inscritos Jasmin" + devJasmin.getConteudosInscritos());
        devJasmin.progredir();
        System.out.println("--");
        System.out.println("Conteúdos Concluidos Jasmin" + devJasmin.getConteudosConcluidos());
        devJasmin.progredir();
        System.out.println("Conteúdos Inscritos Jasmin" + devJasmin.getConteudosInscritos());
        System.out.println("XP: " + devJasmin.calcularTotalXP());
        System.out.println("---------------");

        Dev devJoao = new Dev();
        devJoao.setNome("Joao");
        devJoao.inscrever(bootCamp);
        System.out.println("Conteúdos Inscritos" + devJoao.getConteudosInscritos());
        devJoao.progredir();
        System.out.println("--");
        System.out.println("Conteúdos Concluidos João" + devJoao.getConteudosConcluidos());
        System.out.println("Conteúdos Inscritos" + devJoao.getConteudosInscritos());
        System.out.println("XP: " + devJoao.calcularTotalXP());
    }
}

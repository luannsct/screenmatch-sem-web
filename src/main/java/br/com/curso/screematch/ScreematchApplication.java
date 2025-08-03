package br.com.curso.screematch;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import br.com.curso.screematch.model.DadosSerie;
import br.com.curso.screematch.services.ConsumoAPI;
import br.com.curso.screematch.services.ConverteDados;

@SpringBootApplication
public class ScreematchApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScreematchApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		var consumoApi = new ConsumoAPI();

		var json = consumoApi.obterDados("http://www.omdbapi.com/?t=gilmore+girls&apikey=e5288d06");
		// System.out.println(json);
		ConverteDados conversor = new ConverteDados();
		DadosSerie dados = conversor.obterDados(json, DadosSerie.class);
		System.out.println(dados);
	}
}

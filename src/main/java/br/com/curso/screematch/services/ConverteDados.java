package br.com.curso.screematch.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import br.com.curso.screematch.model.DadosSerie;

public class ConverteDados implements IConverteDados{
    private ObjectMapper mapper = new ObjectMapper();

    @Override
    public <T> T obterDados(String json, Class<T> classe) {
        try {
            return mapper.readValue(json, classe);    
        } catch (JsonProcessingException e) {
            System.err.println("Oops... ");
            throw new RuntimeException(e);
        }
        
    }

    
}

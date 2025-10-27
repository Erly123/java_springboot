package br.com.choquelayne.app1_springboot.repository;

import org.springframework.stereotype.Repository;

@Repository
public class MensagemRepository {
    public String obterMensagem() {
        return "OLA";
    }
}

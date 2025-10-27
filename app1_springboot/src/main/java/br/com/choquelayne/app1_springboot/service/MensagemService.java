package br.com.choquelayne.app1_springboot.service;

import org.springframework.stereotype.Service;

import br.com.choquelayne.app1_springboot.repository.MensagemRepository;

@Service
public class MensagemService {

    private final MensagemRepository mensagemRepository;

    public MensagemService(MensagemRepository mensagemRepository){
        this.mensagemRepository = mensagemRepository;
    }

    public String obterMensagem() {
        return mensagemRepository.obterMensagem();
    }
    
}

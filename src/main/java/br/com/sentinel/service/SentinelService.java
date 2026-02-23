package br.com.sentinel.service;

import br.com.sentinel.model.Sentinel;
import br.com.sentinel.repository.SentinelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SentinelService {


    private final SentinelRepository sentinelRepository;
    public SentinelService(SentinelRepository sentinelRepository) {
        this.sentinelRepository = sentinelRepository;
    }
    public Sentinel save(Sentinel sentinel) {
        return sentinelRepository.save(sentinel);
    }

    public List<Sentinel> findAllSentinels() {
        return sentinelRepository.findAll();
    }

    public Sentinel findById(Long id) {
        return sentinelRepository.findById(id).orElseThrow();
    }

    public void delete(Long id) {
        sentinelRepository.deleteById(id);
    }

    public Sentinel update(Long id,Sentinel sentinel) {
        sentinel.setId(id);
        sentinel.setName(sentinel.getName());
        sentinel.setNameUser(sentinel.getNameUser());
        sentinel.setPassword(sentinel.getPassword());
        return sentinelRepository.save(sentinel);
    }
}

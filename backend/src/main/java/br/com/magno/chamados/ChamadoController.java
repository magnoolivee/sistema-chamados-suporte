package br.com.magno.chamados;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/chamados")
public class ChamadoController {
    private final ChamadoRepository repository;

    public ChamadoController(ChamadoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Chamado> listar(@RequestParam(required = false) String status) {
        if (status == null) return repository.findAll();
        return repository.findByStatus(status);
    }

    @PostMapping
    public Chamado abrir(@RequestBody Chamado chamado) {
        chamado.setStatus("ABERTO");
        return repository.save(chamado);
    }

    @PatchMapping("/{id}/status")
    public Chamado mudarStatus(@PathVariable Long id, @RequestParam String status) {
        Chamado chamado = repository.findById(id).orElseThrow();
        chamado.setStatus(status);
        return repository.save(chamado);
    }
}

package unicesumar.school.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import unicesumar.school.models.AlunoModel;
import unicesumar.school.repositories.AlunoRepository;

import java.util.List;

@Service
public class AlunoService {

    @Autowired
    private AlunoRepository alunoRepository;

    public AlunoModel criarAluno(AlunoModel alunoModel) {
        return alunoRepository.save(alunoModel);
    }

    public List<AlunoModel> buscarTodosAlunos() {
        return alunoRepository.findAll();
    }

    public AlunoModel buscarPorId(Long id) {
        return alunoRepository.findById(id).get();
    }

    public void deletarAluno(Long id) {
        alunoRepository.deleteById(id);
    }

    public AlunoModel atualizarAluno(Long id, AlunoModel newAluno) {
        AlunoModel aluno = alunoRepository.findById(id).get();
        if (newAluno.getNome() != null)
            aluno.setNome(newAluno.getNome());
        if (newAluno.getMatricula() != null)
            aluno.setMatricula(newAluno.getMatricula());
        if (newAluno.getEmail() != null)
            aluno.setEmail(newAluno.getEmail());

        return alunoRepository.save(aluno);
    }

}

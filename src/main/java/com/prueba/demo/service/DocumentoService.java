<<<<<<< HEAD
package com.prueba.demo.service;

import com.prueba.demo.model.Documento;
import com.prueba.demo.repository.DocumentoRepository;
=======
package com.steampunk.wiki.service;

import com.steampunk.wiki.model.Documento;
import com.steampunk.wiki.repository.DocumentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
>>>>>>> origin/rama-documento
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DocumentoService {

<<<<<<< HEAD
    private final DocumentoRepository documentoRepository;

    public DocumentoService(DocumentoRepository documentoRepository) {
        this.documentoRepository = documentoRepository;
    }
=======
    @Autowired
    private DocumentoRepository documentoRepository;
>>>>>>> origin/rama-documento

    public List<Documento> obtenerTodos() {
        return documentoRepository.findAll();
    }

<<<<<<< HEAD
    public Optional<Documento> obtenerPorId(Integer id) {
        return documentoRepository.findById(id);
    }

    // Cambiado de "guardarDocumento" a "guardar" para que coincida con el Controller
    public Documento guardar(Documento documento) {
        return documentoRepository.save(documento);
    }

    // Agregamos la función "actualizar" que pedía el Controller
    public Documento actualizar(Integer id, Documento documentoActualizado) {
        if (documentoRepository.existsById(id)) {
            documentoActualizado.setIdDocumento(id);
            return documentoRepository.save(documentoActualizado);
        }
        return null;
    }

    // Agregamos la función "eliminar" que pedía el Controller
    public void eliminar(Integer id) {
=======
    public Optional<Documento> obtenerPorId(Long id) {
        return documentoRepository.findById(id);
    }

    public Documento guardarDocumento(Documento documento) {
        return documentoRepository.save(documento);
    }

    public void eliminarDocumento(Long id) {
>>>>>>> origin/rama-documento
        documentoRepository.deleteById(id);
    }
}
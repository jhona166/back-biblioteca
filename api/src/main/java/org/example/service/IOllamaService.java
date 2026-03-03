package org.example.service;

import org.example.dto.GenerarPreguntasRequest;
import org.example.dto.GenerarPreguntasResponse;

public interface IOllamaService {
    GenerarPreguntasResponse generarPreguntas(GenerarPreguntasRequest req);
}
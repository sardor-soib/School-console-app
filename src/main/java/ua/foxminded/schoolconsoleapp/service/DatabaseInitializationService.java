package ua.foxminded.schoolconsoleapp.service;

import ua.foxminded.schoolconsoleapp.service.exception.DomainException;

public interface DatabaseInitializationService {

    void generateData() throws DomainException;
}


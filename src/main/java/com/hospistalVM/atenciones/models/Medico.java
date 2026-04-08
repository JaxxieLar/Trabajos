package com.hospistalVM.atenciones.models;

import jakarta.persistence.Embedded;

public class Medico {

    @Embedded
    private Audit audit = new Audit();
}

package com.example.metarapp.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "metar", schema = "metarscheme")
public class MetarEntity {

    @Id
    @Column(name = "icao_code")
    private String icaoCode;
    @Column(name = "metar_info")
    private String metarInfo;

    public String getIcaoCode() {
        return icaoCode;
    }

    public void setIcaoCode(String icaoCode) {
        this.icaoCode = icaoCode;
    }

    public String getMetarInfo() {
        return metarInfo;
    }

    public void setMetarInfo(String metar_info) {
        this.metarInfo = metar_info;
    }

}

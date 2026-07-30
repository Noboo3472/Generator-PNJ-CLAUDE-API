package com.pnjgenerator.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pnjgenerator.modelPNJ.PNJ;

public class PNJParser {
    public PNJ parse (String jsonBrut) throws Exception{
        String jsonNettoye = nettoyerJson(jsonBrut);

        ObjectMapper mapper = new ObjectMapper();
        return  mapper.readValue(jsonNettoye, PNJ.class);

    }

    private String nettoyerJson(String jsonBrut) {
        return jsonBrut
                .replace("```json", "")
                .replace("```", "")
                .trim();
    }
}

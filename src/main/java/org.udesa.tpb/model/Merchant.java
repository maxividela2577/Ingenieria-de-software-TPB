package org.udesa.tpb.model;

public record Merchant(String id, String privateCredential) {
    public Merchant {
        Utils.nonBlank(id, "id");
        Utils.nonBlank(privateCredential, "privateCredential");
    }
}
package org.example.encryptable10;

class RSA implements Encryptable{
    public String encrypt(String data) {
        return "RSA_" + data;
    }

    public String decrypt(String encryptedData) {
        return encryptedData.replace("RSA_", "");
    }

}

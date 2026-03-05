package org.example.encryptable10;

class AES implements Encryptable{
    public String encrypt(String data) {
        return "AES_" + data;
    }

    public String decrypt(String encryptedData) {
        return encryptedData.replace("AES_", "");
    }
}

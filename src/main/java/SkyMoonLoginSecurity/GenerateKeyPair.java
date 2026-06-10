package SkyMoonLoginSecurity;

import org.bouncycastle.util.io.pem.PemObject;
import org.bouncycastle.util.io.pem.PemWriter;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;

public class GenerateKeyPair {

    private static final String ALGORITHM = "RSA";
    private static final int KEY_SIZE = 2048;

    public static void main(String[] args) throws NoSuchAlgorithmException, IOException {

        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(ALGORITHM);

        keyPairGenerator.initialize(KEY_SIZE);

        KeyPair keyPair = keyPairGenerator.generateKeyPair();

        writePemFile("PUBLIC KEY", keyPair.getPublic().getEncoded(), "pub.pem");

        writePemFile("PRIVATE KEY", keyPair.getPrivate().getEncoded(), "pri.pem");
    }

    private static void writePemFile(
            String type,
            byte[] key,
            String fileName) throws IOException {

        try (PemWriter pemWriter = new PemWriter(
                new OutputStreamWriter(new FileOutputStream(fileName)))) {

            PemObject pemObject = new PemObject(type, key);

            pemWriter.writeObject(pemObject);
        }
    }
}

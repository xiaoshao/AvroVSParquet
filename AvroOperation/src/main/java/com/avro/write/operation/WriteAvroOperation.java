package com.avro.write.operation;

import com.avro.items.User;
import org.apache.avro.file.DataFileWriter;
import org.apache.avro.io.DatumWriter;
import org.apache.avro.specific.SpecificDatumWriter;

import java.io.File;
import java.io.IOException;
import java.util.Random;

public class WriteAvroOperation {
    public static void main(String[] args) throws IOException {

        User user = new User();
        user.setId(10000L);
        user.setUuid("the uuid is xxx");

        DatumWriter<User> writer = new SpecificDatumWriter<>(User.class);
        DataFileWriter<User> fileWriter = new DataFileWriter<>(writer);
        fileWriter.create(user.getSchema(), new File("./output/output.avro"));


        Random random = new Random();
        for (int index = 0; index < 10000; index++){

            User user1 = new User();
            user1.setId(random.nextLong());
            user1.setUuid("the uuid is xxx");
            fileWriter.append(user);
        }
        fileWriter.close();
    }
}

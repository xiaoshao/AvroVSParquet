package com.generate.operation;

import org.apache.avro.Schema;
import org.apache.avro.SchemaBuilder;

public class GenerateASVC {

    public static void main(String[] args) {
        Schema user = SchemaBuilder.record("User")
                .namespace("com.avro.items")
                .fields()
                .requiredLong("id")
                .requiredString("uuid")
                .endRecord();

        System.out.println(user.toString());
    }
}

package com.parquet.operation;

import org.apache.parquet.example.data.Group;
import org.apache.parquet.example.data.simple.SimpleGroupFactory;
import org.apache.parquet.hadoop.ParquetFileWriter;
import org.apache.parquet.hadoop.ParquetWriter;
import org.apache.parquet.hadoop.example.ExampleParquetWriter;
import org.apache.parquet.hadoop.metadata.CompressionCodecName;
import org.apache.parquet.io.LocalOutputFile;
import org.apache.parquet.io.OutputFile;
import org.apache.parquet.schema.LogicalTypeAnnotation;
import org.apache.parquet.schema.MessageType;
import org.apache.parquet.schema.PrimitiveType;
import org.apache.parquet.schema.Types;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Random;

public class WriteParquetOperation {
    public static void main(String[] args) throws IOException {

        LocalOutputFile outputParquetFile = new LocalOutputFile(Path.of("./output/output.parquet"));
        ParquetWriter writer = ExampleParquetWriter.builder(outputParquetFile)
                .withWriteMode(ParquetFileWriter.Mode.CREATE)
                .withCompressionCodec(CompressionCodecName.ZSTD)
                .withType(createMessageType())
                .build();

        SimpleGroupFactory simpleGroupFactory = new SimpleGroupFactory(createMessageType());

        Random random = new Random();
        for (int index = 0; index < 10000; index++) {
            Group group = simpleGroupFactory.newGroup();
            group.add("id", random.nextLong());
            group.add("uuid", "the uuid is xxx");
            writer.write(group);
        }

        writer.close();
    }

    public static MessageType createMessageType() {
        Types.MessageTypeBuilder messageTypeBuilder = Types.buildMessage();

        messageTypeBuilder.required(PrimitiveType.PrimitiveTypeName.INT64).named("id")
                .required(PrimitiveType.PrimitiveTypeName.BINARY).as(LogicalTypeAnnotation.stringType()).named("uuid");

        return messageTypeBuilder.named("user");
    }
}

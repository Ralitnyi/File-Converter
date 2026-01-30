package com.converter.converter;

import com.converter.generator.Generator;
import com.converter.generator.GeneratorFactory;
import com.converter.model.DataRecord;
import com.converter.parser.Parser;
import com.converter.parser.ParserFactory;
import com.converter.validator.DataValidator;

import java.util.List;

public class FileConverter implements ConversionStrategy {

    private final Parser parser;

    private final Generator generator;

    public FileConverter(final String inputPath, final String outputPath) {
        this.parser = ParserFactory.createParser(inputPath);
        this.generator = GeneratorFactory.createGenerator(outputPath);
    }

    public FileConverter(final Parser inputParser,
                         final Generator outputGenerator) {
        this.parser = inputParser;
        this.generator = outputGenerator;
    }

    @Override
    public void convert(final String inputPath, final String outputPath) {
        DataValidator.validateInputFile(inputPath);
        DataValidator.validateOutputFile(outputPath);

        List<DataRecord> records = parse(inputPath);

        DataValidator.validateData(records);

        generate(records, outputPath);
    }

    @Override
    public List<DataRecord> parse(final String inputPath) {
        return parser.parse(inputPath);
    }

    @Override
    public void generate(final List<DataRecord> records,
                         final String outputPath) {
        generator.generate(records, outputPath);
    }

    public Parser getParser() {
        return parser;
    }

    public Generator getGenerator() {
        return generator;
    }
}

package com.converter;

import com.converter.cli.ConverterFacade;

public final class Main {

    private Main() {
    }

    public static void main(final String[] args) {
        ConverterFacade facade = new ConverterFacade();
        int exitCode = facade.execute(args);
        System.exit(exitCode);
    }
}

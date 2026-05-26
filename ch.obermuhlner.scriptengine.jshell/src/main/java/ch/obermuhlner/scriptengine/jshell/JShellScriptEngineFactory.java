package ch.obermuhlner.scriptengine.jshell;

import javax.script.ScriptEngine;
import javax.script.ScriptEngineFactory;
import java.util.Arrays;
import java.util.List;

/**
 * Factory for {@link JShellScriptEngine}.
 */
public class JShellScriptEngineFactory implements ScriptEngineFactory {

    @Override
    public String getEngineName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getEngineVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getExtensions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getMimeTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getLanguageName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getLanguageVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object getParameter(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getMethodCallSyntax(String obj, String method, String... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getOutputStatement(String toDisplay) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getProgram(String... statements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ScriptEngine getScriptEngine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

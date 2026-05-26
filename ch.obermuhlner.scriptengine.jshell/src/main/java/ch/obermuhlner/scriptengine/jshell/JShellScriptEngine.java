package ch.obermuhlner.scriptengine.jshell;

import javax.script.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.util.*;

/**
 * Script engine for JShell.
 */
public class JShellScriptEngine implements ScriptEngine, Compilable {

    private ScriptContext context = new SimpleScriptContext();

    @Override
    public ScriptContext getContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setContext(ScriptContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Bindings createBindings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Bindings getBindings(int scope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setBindings(Bindings bindings, int scope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void put(String key, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object get(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ScriptEngineFactory getFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object eval(Reader reader) throws ScriptException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object eval(String script) throws ScriptException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object eval(Reader reader, ScriptContext context) throws ScriptException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object eval(String script, ScriptContext context) throws ScriptException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object eval(Reader reader, Bindings bindings) throws ScriptException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object eval(String script, Bindings bindings) throws ScriptException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompiledScript compile(Reader reader) throws ScriptException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompiledScript compile(String script) throws ScriptException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String readScript(Reader reader) throws ScriptException {
        try {
            StringBuilder s = new StringBuilder();
            BufferedReader bufferedReader = new BufferedReader(reader);
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                s.append(line);
                s.append("\n");
            }
            return s.toString();
        } catch (IOException e) {
            throw new ScriptException(e);
        }
    }
}

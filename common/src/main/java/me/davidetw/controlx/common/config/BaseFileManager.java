package me.davidetw.controlx.common.config;

import com.google.common.io.ByteStreams;
import me.davidetw.controlx.common.config.abstraction.ConfigValue;
import me.davidetw.controlx.common.config.abstraction.placeholder.ConfigColourable;
import me.davidetw.controlx.common.config.abstraction.placeholder.ConfigPlaceholder;
import me.davidetw.controlx.common.config.adapter.ConfigAdapter;
import me.davidetw.controlx.common.plugin.AbstractControlXPlugin;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBootstrap;

import java.io.*;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public final class BaseFileManager implements FileManager {

    private final ControlXBootstrap boostrap;
    private final AbstractControlXPlugin plugin;

    public BaseFileManager(AbstractControlXPlugin plugin) {
        this.plugin = plugin;
        this.boostrap = plugin.getBoostrap();

        createFiles();
    }

    @Override
    public List<String> getFilesName() {
        return new ArrayList<>(plugin.getConfigClassFileMap().values());
    }

    @Override
    public void createFiles() {
        File baseFolder = boostrap.getBaseFolder();
        if (!baseFolder.exists()) baseFolder.mkdirs();

        for (String file : getFilesName()) {
            createFile(getFileFromName(file));
        }
    }

    @Override
    public void createFile(File file) {
        if (file.exists()) return;

        try {
            file.createNewFile();
        } catch (IOException e) {
            boostrap.sendException("Error while creating file " + file.getPath() + ".", e);
        }

        // copyFile("proxy/" + file.getName(), file);
        copyFile(file.getName(), file);
    }

    @Override
    public void copyFile(String sourceLocation, File destination) {
        try (InputStream is = boostrap.getResourceStream(sourceLocation);
             OutputStream os = new FileOutputStream(destination)) {
            ByteStreams.copy(is, os);
        } catch (IOException e) {
            boostrap.sendException("Error while copying file from jar to " + destination.getPath() + ".", e);
        }
    }

    @Override
    public void load() {
        plugin.getConfigClassFileMap()
                .forEach((key, value) -> loadConfig(key, plugin.provideConfigAdapter(getFileFromName(value).toPath())));
    }

    private void loadConfig(Class<?> configClass, ConfigAdapter adapter) {
        /*
         * This file is part of LuckPerms, licensed under the MIT License.
         *
         *  Copyright (c) lucko (Luck) <luck@lucko.me>
         *  Copyright (c) contributors
         *
         *  Permission is hereby granted, free of charge, to any person obtaining a copy
         *  of this software and associated documentation files (the "Software"), to deal
         *  in the Software without restriction, including without limitation the rights
         *  to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
         *  copies of the Software, and to permit persons to whom the Software is
         *  furnished to do so, subject to the following conditions:
         *
         *  The above copyright notice and this permission notice shall be included in all
         *  copies or substantial portions of the Software.
         *
         *  THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
         *  IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
         *  FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
         *  AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
         *  LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
         *  OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
         *  SOFTWARE.
         */

        List<ConfigValue<?>> values = Arrays.stream(configClass.getFields())
                .filter(field -> Modifier.isStatic(field.getModifiers()))
                .filter(field -> ConfigValue.class.equals(field.getType()))
                .map(field -> {
                    try {
                        return (ConfigValue<?>) field.get(null);
                    } catch (IllegalAccessException e) {
                        throw new RuntimeException(e);
                    }
                })
                .collect(Collectors.toList());

        // TODO: Update: Fare che se non è impostata la path va a modificarla e inserire il valore di default?

        for (ConfigValue<?> value : values) {
            value.loadValue(adapter);
        }

        for (ConfigValue<?> value : values) {
            if (value instanceof ConfigPlaceholder) {
                ((ConfigPlaceholder) value).replacePlaceholder("prefix", plugin.getConfigPrefix());
            }

            if (value instanceof ConfigColourable) {
                ((ConfigColourable) value).applyColor(boostrap);
            }

        }
    }

    @Override
    public File getFileFromName(String name) {
        return new File(boostrap.getBaseFolder(), name + ".yml");
    }

}

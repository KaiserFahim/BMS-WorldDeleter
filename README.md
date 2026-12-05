# WorldDeleter

Small Folia/Paper plugin that runs configured console commands after the server has fully loaded.

By default it runs:

```text
world delete minecraft:events --confirm
world delete minecraft:duels --confirm
```

## Build

```bash
mvn clean package
```

The plugin jar will be created at:

```text
target/WorldDeleter.jar
```

## Install

1. Put `target/WorldDeleter.jar` into your Minecraft server `plugins` folder.
2. Start the server once.
3. Edit `plugins/WorldDeleter/config.yml` if you want to change the commands or delay.
4. Restart the server.

The commands are dispatched from console after `ServerLoadEvent`, then after `delay-seconds` from `plugins/WorldDeleter/config.yml`.

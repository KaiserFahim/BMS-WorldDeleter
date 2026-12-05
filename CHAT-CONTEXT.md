# Related saved chats

## Add startup world deletion

Chat ID: 019fbfb2-1ed9-7f51-9fbe-a4d9c438fce6

`minimum-delay-ticks: 300` means the plugin will **never run earlier than 300 ticks** after the server loaded.

In Minecraft:

```text
20 ticks = 1 second
300 ticks = 15 seconds
```

So this config:

```yml
delay-seconds: 5
minimum-delay-ticks: 300
```

will still wait **15 seconds**, because 5 seconds is lower than the minimum.

This config:

```yml
delay-seconds: 30
minimum-delay-ticks: 300
```

will wait **30 seconds**, because 30 seconds is higher than the minimum.

If you do not want this safety limit, set:

```yml
minimum-delay-ticks: 0
```


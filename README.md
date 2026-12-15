# Jauri Maven Plugin

Runs the [Jauri engine](https://github.com/zyneonapex/jauri-engine) from Maven.

```sh
mvn jauri:dev       # frontend server and app, restart on changes
mvn jauri:bundle    # installers and archives for this system
```

**Status:** skeleton. The goals exist and tell you that they are not implemented yet. See [ROADMAP.md](ROADMAP.md).

## Usage

```xml
<plugin>
  <groupId>com.zyneonstudios.apex</groupId>
  <artifactId>jauri-maven-plugin</artifactId>
  <version>0.1.0-SNAPSHOT</version>
</plugin>
```

## Build

You need a JDK 25 and `jauri-engine` in your local Maven repository.

```sh
mvn verify
```

## License

MIT, see [LICENSE](LICENSE).

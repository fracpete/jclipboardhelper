# RELEASE

Switch to Java 11+.

Use the following command to make a new release:

```bash
mvn release:clean release:prepare release:perform
```

After the release run:

```bash
git push
```

Then go to the following URL and publish the artifact:

```
https://central.sonatype.com/publishing/deployments
```

Update the Maven artifact version in [README.md](README.md#maven)

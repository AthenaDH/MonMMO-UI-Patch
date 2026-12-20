# Auto-follow on move to party front (client 0.2.226)

Moving a Pokemon to slot 1 also sends the follower command (`/walkfirst v1 <uid>`).
`AutoFollow.java` is the runtime helper (reflection, because client class `ab` and package `ab` clash in javac).
`Patch.java` (ASM 9.9) rewires `z/h/cc` (a(II), a(I)) and stock `ab$dx` (a(II)) to call it.
Build: JDK 25, javac AutoFollow.java, run Patch on the 226 classes, jar them as MonMMO-DG-AutoFollow.jar placed before the Patch jar in MonMMO.cfg.

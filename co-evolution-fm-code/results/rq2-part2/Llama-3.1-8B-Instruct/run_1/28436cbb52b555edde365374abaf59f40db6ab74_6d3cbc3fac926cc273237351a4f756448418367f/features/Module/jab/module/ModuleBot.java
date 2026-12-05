package jab;
```java
class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public ModuleBot(Targeting t, SelectEnemy se) { 
        super(t);
        this.selectedSelectEnemy = se;
    }

    // other existing code
}
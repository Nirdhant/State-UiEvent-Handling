# State & Event Management in Jetpack Compose

Managing states and UI events in Jetpack Compose can be challenging, especially if we have multiple different states and events to handle in a single screen. If not managed properly, it could run into critical issues like:

1. ❌ **UI Not Updating Correctly** — State modifications aren't properly observed by the recomposition cycle.
2. 🔄 **Events Being Triggered Multiple Times** — Side-effects fire repeatedly during configuration changes or recompositions.
3. 💾 **Lost UI Events After a Configuration Change** — Screen rotations or theme switches resetting active input fields or loading indicators.
4. ⚡ **Inefficient Recomposition** — Fragmented state observers triggering global recompositions, negatively affecting the overall performance.

---

## 🚀 Project Overview

The repository is structured into two main Git branches to separate these concepts:

### **1. Master Branch**
Contains the implementation of both the **Traditional Compose State** and the **Safe Unified State** :
*   **Traditional Approach (`ComposeViewModel` & `ComposeUI`)**
*   **Modern State-Only Approach (`StateViewModel` & `StateUI`)**: 

### **2. Event Branch**
Extends the unified state approach to handle all UI events and one-time side effects

---

## 📂 Project Structure

### **Master Branch Directory Structure**
```text
└── UI Project (master)
    └── app/src/main/java/com/example/ui/
        ├── MainActivity.kt          
        └── viewmodels/
            ├── ComposeViewModel.kt 
            ├── ComposeUI.kt         
            ├── StateViewModel.kt   
            └── StateUI.kt          
```

### **Event Branch Directory Structure**
```text
└── UI Project (event)
    └── app/src/main/java/com/example/ui/
        └── viewmodels/
            ├── StateViewModel.kt    
            └── StateUI.kt           
```

---


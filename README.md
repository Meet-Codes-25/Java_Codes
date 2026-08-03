<div align="center">

# ☕ Java Practice Repository

### Learning • Practicing • Building

</div>

---

## 📖 About This Repository

Welcome to my **Java Practice Repository**.

This repository contains all the Java programs I write while learning **Core Java**. It serves as a record of my learning journey and includes programs based on:

- ☕ Core Java
- 🧩 Object-Oriented Programming (OOP)
- 📚 Collections Framework
- ⚠️ Exception Handling
- 📂 File Handling
- 📝 Problem Solving
- 💻 Practice Programs

---

# 🚀 My Git & GitHub Learning Journey

**Date:** **01/08/2026**

Today I started learning **Git** and **GitHub**.

---

# 📝 Step 1: Create a GitHub Account

Create your GitHub account.

Example:

```text
Meet-Codes-25
```

---

# 📝 Step 2: Install Git

Download and install **Git for Windows**.

It also installs **Git Bash**, which allows us to use Git commands.

---

# 📝 Step 3: Configure Git

Run the following commands:

```bash
git config --global user.name "GitHub Username"
git config --global user.email "GitHub Email"
```

Verify the configuration:

```bash
git config --list
```

---

# 🔗 Two Ways to Connect a Project with GitHub

---

## 📌 Method 1: Clone an Existing GitHub Repository

Use this method when the repository already exists on GitHub.

### Clone the repository

```bash
git clone <repository-url>
```

This creates a local copy of the repository.

Move inside the repository:

```bash
cd <repository-name>
```

Write or modify your code.

Stage the changes:

```bash
git add .
```

For a single file:

```bash
git add <file-name>
```

Create a commit:

```bash
git commit -m "Commit Message"
```

A commit is like a **snapshot** of your project.

Push the changes:

```bash
git push origin main
```

---

## 📌 Method 2: Existing Local Project → GitHub

Use this method when the project already exists on your computer.

Initialize Git:

```bash
git init
```

Stage all files:

```bash
git add .
```

Create the first commit:

```bash
git commit -m "Initial Commit"
```

Rename the branch (if needed):

```bash
git branch -M main
```

Connect the local repository with GitHub:

```bash
git remote add origin <repository-url>
```

Check the remote repository:

```bash
git remote -v
```

Push the project:

```bash
git push -u origin main
```

### ⚠️ Note

If your GitHub repository already contains a **README.md** file, run:

```bash
git pull origin main --allow-unrelated-histories
```

Then push again:

```bash
git push -u origin main
```

---

# 📚 Basic Git Commands

| Command | Explanation |
|---------|-------------|
| `git init` | Initializes Git in the current folder. |
| `git clone <url>` | Downloads a repository from GitHub. |
| `git status` | Shows the current status of the repository. |
| `git add <file>` | Stages a single file. |
| `git add .` | Stages all changed files. |
| `git commit -m "message"` | Creates a snapshot of the staged files. |
| `git branch` | Shows the current branch. |
| `git branch -M main` | Renames the current branch to **main**. |
| `git remote add origin <url>` | Connects the local repository to GitHub. |
| `git remote -v` | Shows the connected remote repository. |
| `git pull origin main` | Downloads the latest changes from GitHub. |
| `git push origin main` | Uploads commits to GitHub. |
| `git push -u origin main` | Pushes commits and sets the upstream branch. |

---

# 💻 Basic Terminal Commands

| Command | Explanation |
|---------|-------------|
| `pwd` | Shows the current working directory. |
| `ls` | Lists files and folders. |
| `ls -a` | Lists all files, including hidden files. |
| `cd <folder-name>` | Moves into a folder. |
| `cd ..` | Moves back one folder. |
| `clear` | Clears the terminal screen (Git Bash). |

---

# 📌 Git Workflow

### Existing GitHub Repository

```text
GitHub Repository
        ↓
git clone
        ↓
Write Code
        ↓
git add
        ↓
git commit
        ↓
git push
```

---

### Existing Local Project

```text
Local Project
        ↓
git init
        ↓
git add
        ↓
git commit
        ↓
git branch -M main
        ↓
git remote add origin
        ↓
git push
```

---

# ⭐ Important Notes

- **Git** is a Version Control System.
- **GitHub** is a cloud platform that hosts Git repositories.
- **Local Repository** → Repository stored on your computer.
- **Remote Repository** → Repository stored on GitHub.
- **origin** → The default nickname of your remote GitHub repository.
- A **commit** is a snapshot of your project.
- Every project should usually have its own Git repository.

---

<div align="center">

### 🚀 Keep Learning • Keep Building • Keep Improving

</div>
# 💎 ZlAutoGive

A **lightweight, powerful, and fully configurable Minecraft plugin** that automatically gives players the **vanilla drops of blocks directly to their inventory**.

Perfect for servers that want to **streamline resource collection** while keeping the **vanilla Minecraft experience intact**.

---

## ✨ Overview

ZlAutoGive is designed to make mining and harvesting smoother by **sending drops directly to the player's inventory**, while still respecting **vanilla mechanics such as Silk Touch, Fortune, and natural drop chances**.

With ZlAutoGive, you can:

* 💎 Automatically receive **block and item drops directly in your inventory**.
* 🍏 Get **apple drops from leaves** with the same probability as vanilla Minecraft.
* 🛠 Fully support **Silk Touch and Fortune enchantments**.
* 🎛 Apply **multipliers based on permissions** (VIP, MVP, etc.).
* 📦 Handle **full inventories gracefully**, dropping items to the ground with a warning message.
* ⚡ Enable or disable the system dynamically and reload configurations easily.

---

## 🧩 Features

* ✅ Automatic vanilla drops to inventory
* ✅ Full **Silk Touch & Fortune** support
* ✅ **Permission-based multipliers** (`zlautogive.multiplier.X`)
* ✅ Configurable messages with **color support** (`&`, `&x`, `&#hex`)
* ✅ Inventory full handling with **automatic item drop + warning message**
* ✅ Compatible with **Minecraft 1.18+**
* ✅ **Lightweight and optimized** for performance

---

## ⚙ Configuration

ZlAutoGive includes two configuration files:

* **`config.yml`** – Controls the plugin system and multipliers.
* **`messages.yml`** – Contains all customizable messages and prefixes.

### Example configuration

```yaml
system-enabled: true

multipliers:
  vip: 3
  mvp: 5
```

### Example message configuration

```yaml
inventory-full: "%prefix%&cYour inventory is full! Dropped &b%amount%x &f%item%"
```

---

## 📝 Commands

| Command              | Permission              | Description                                |
| -------------------- | ----------------------- | ------------------------------------------ |
| `/zlautogive on`     | `zlautogive.admin` / OP | Enable the system (applies after restart)  |
| `/zlautogive off`    | `zlautogive.admin` / OP | Disable the system (applies after restart) |
| `/zlautogive reload` | `zlautogive.admin` / OP | Reload configuration and messages          |
| `/zlautogive`        | `zlautogive.use`        | Show help message                          |

---

## 🔑 Permissions

| Permission                | Description                                      |
| ------------------------- | ------------------------------------------------ |
| `zlautogive.admin`        | Access to admin commands                         |
| `zlautogive.use`          | Allows using the help command                    |
| `zlautogive.multiplier.X` | Applies a drop multiplier (X = value configured) |

Example:

```
zlautogive.multiplier.3
```

---

## 🎨 Customization

ZlAutoGive allows extensive customization:

* Full **color code support** (`&`, `&#hex`, `&x`)
* Custom **message prefixes**
* Configurable **multipliers per permission group**
* Fully editable **messages.yml**

Compatible with permission plugins like **LuckPerms**.

---

## 💡 Why use ZlAutoGive?

* Saves players time while **preserving vanilla gameplay**.
* Perfect for **survival, semi-vanilla, and economy servers**.
* Fully **configurable and permission-based**.
* Lightweight and designed to **minimize server impact**.

---

## 🚀 Installation

1. Download the latest release.
2. Place `ZlAutoGive.jar` in your server's `/plugins` folder.
3. Start your server to generate the configuration files.
4. Edit `config.yml` and `messages.yml` to your preference.
5. Reload the plugin using `/zlautogive reload`.

---

## 📦 Requirements

* **Minecraft:** 1.18 or higher
* **Server Software:** Paper, Spigot, or Purpur

---

## 📣 Support & Credits

Developed by **Zeralyth Studios**.

If you encounter bugs or want to request features, please **open an issue on GitHub**.

---

### 🎉 Enjoy faster mining and harvesting while keeping Minecraft fully vanilla! 🍀💎

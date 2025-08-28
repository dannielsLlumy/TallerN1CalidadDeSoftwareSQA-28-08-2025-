# ===== FLYWEIGHT =====
class TreeType:
    def __init__(self, name, color, texture):
        self.name = name
        self.color = color
        self.texture = texture

    def draw(self, x, y):
        print(f"Dibujando {self.name} de color {self.color} con textura {self.texture} en ({x}, {y})")

# ===== FLYWEIGHT FACTORY =====
class TreeFactory:
    _types = {}

    @staticmethod
    def get_type(name, color, texture):
        key = (name, color, texture)
        if key not in TreeFactory._types:
            TreeFactory._types[key] = TreeType(name, color, texture)
        return TreeFactory._types[key]


# ===== CONTEXTO =====
class Tree:
    def __init__(self, x, y, tree_type: TreeType):
        self.x = x
        self.y = y
        self.tree_type = tree_type

    def draw(self):
        self.tree_type.draw(self.x, self.y)


# ===== USO =====
if __name__ == "__main__":
    forest = []

    oak_type = TreeFactory.get_type("Roble", "Verde", "rugosa.png")
    pine_type = TreeFactory.get_type("Pino", "Oscuro", "fina.png")

    forest.append(Tree(10, 20, oak_type))
    forest.append(Tree(15, 25, pine_type))
    forest.append(Tree(30, 40, oak_type))  
    forest.append(Tree(50, 60, pine_type)) 

    for tree in forest:
        tree.draw()
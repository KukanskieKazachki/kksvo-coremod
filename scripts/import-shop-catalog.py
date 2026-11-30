import csv
import sys
import json

source = sys.argv[1]

catalog_file = open("imported-shop-catalog.items-registry.generated.kt", "w+", encoding="utf-8")
localization_file = open("imported-shop-catalog.locale_ru-ru.generated.json", "w+", encoding="utf-8")

localization_object: dict[str,str] ={}

def parse_cost(cost: str) -> float:
  if cost[0]=='$':
    cost=cost[1:]
  cost = cost.replace(',', "")
  return float(cost)

categories: dict[str,str] = {
  "Оружие": "ShopCategory.WEAPONS",
  "Боеприпасы": "ShopCategory.AMMUNITION",
  "Размещаемое": "ShopCategory.DEPLOYABLE",
  "Блоки": "ShopCategory.BLOCKS",
  "Прочее": "ShopCategory.OTHER",
  "Техника": "ShopCategory.VEHICLES"
}

for i,line in enumerate(csv.reader(open(source, newline='', encoding="utf-8"))):
  if i == 0:
    continue

  [displayName,id,category_name,cost_formatted,team_sides,uses_items,_,description]=[str(x).strip() for x in line]

  cost = parse_cost(cost_formatted)

  team_sides = map(
    lambda x: "TeamSide.OFFENSE" if x == "РФ" else "TeamSide.DEFENSE",
    team_sides.split(","))

  category = categories[category_name]

  if (len(uses_items)==0):
    uses_str="emptySet()"
  else:
    uses_items = uses_items.split(",")
    uses_str = "setOf(" + ','.join(map(lambda x: '"' + x + '"', uses_items)) + ")"

  catalog_file.write(
    f"    ShopItem(\n" +
    f"      id = \"{id}\",\n" +
    f"      category = {category},\n" +
    f"      cost = {cost},\n" +
    f"      uses = {uses_str},\n" +
    f"      teams = setOf({','.join(team_sides)})\n" +
    f"    ),\n\n"
  )

  localization_object["militarygames.shop.item." + id + ".name"] = displayName
  localization_object["militarygames.shop.item." + id + ".description"] = description

json.dump(localization_object, localization_file, indent=2, ensure_ascii=False)

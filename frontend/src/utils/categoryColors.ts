import type { Category } from "../types/category";

// Muted palette: green leads, nothing neon, so green/red keep meaning
// "money in / money out" elsewhere in the app.
export const CATEGORY_COLORS = [
  "#237447",
  "#c98a1b",
  "#3f5aa6",
  "#b4503f",
  "#7a5ba6",
  "#2e8f9b",
  "#9a5b7e",
  "#6f8f3a",
  "#d98c5f",
  "#8a9a90",
];

export const FALLBACK_CATEGORY_COLOR = "#8a9a90";

/**
 * One colour per top-level category, assigned in creation order within each
 * type (income / expense). The first ten categories of a type are always
 * distinct, and existing colours never change when a new category is added.
 * Sub-categories inherit their parent's colour, because they are part of the
 * parent's slice on the dashboard.
 */
export function buildCategoryColorMap(categories: Category[]) {
  const colors = new Map<string, string>();

  (["EXPENSE", "INCOME"] as const).forEach((type) => {
    categories
      .filter(
        (category) => category.type === type && category.parentId === null,
      )
      .slice()
      .sort(
        (a, b) =>
          a.createdAt.localeCompare(b.createdAt) || a.id.localeCompare(b.id),
      )
      .forEach((category, index) => {
        colors.set(
          category.id,
          CATEGORY_COLORS[index % CATEGORY_COLORS.length],
        );
      });
  });

  categories.forEach((category) => {
    if (category.parentId !== null) {
      colors.set(
        category.id,
        colors.get(category.parentId) ?? FALLBACK_CATEGORY_COLOR,
      );
    }
  });

  return colors;
}

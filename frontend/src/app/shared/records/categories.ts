import { ProductCategories } from "../enum/product-categories";

export const categories: Record<string, ProductCategories> = {
    'cd': ProductCategories.CDs,
    'vinyl': ProductCategories.Vinyls,
    'cassette': ProductCategories.Cassettes,
    'digital': ProductCategories.DigitalDownload,
    'merchandise': ProductCategories.Merchandise
}
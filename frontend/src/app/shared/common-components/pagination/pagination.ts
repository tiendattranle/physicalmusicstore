import { Component, EventEmitter, Input, Output, SimpleChanges } from '@angular/core';

@Component({
  selector: 'pagination',
  standalone: false,
  templateUrl: './pagination.html',
  styleUrl: './pagination.css',
})
export class Pagination {
  @Input() sizeEach!: number;
  options: number[] = [3, 4, 6];
  totalPages!: number;
  @Input() sideButtons: boolean = true;

  @Input() totalRecords!: number;
  @Input() page!: number;

  @Output() sizeEachChange = new EventEmitter<number>();
  @Output() pageChange = new EventEmitter<number>();

  constructor() {}

  ngOnInit() {
    this.updateTotalPages();
  }

  ngOnChanges(changes: SimpleChanges) {
    if (changes['totalRecords']) {
      this.updateTotalPages();      
    }
  }

  changePage(p: number) {
    if (this.page === p) return;
    if (p < 1) {
      this.page = this.totalPages;
    }
    else if (p > this.totalPages) {
      this.page = 1;
    }
    else {
      this.page = p;
    }
    this.pageChange.emit(this.page);
  }

  updateTotalPages() {
    this.totalPages = Math.ceil(this.totalRecords / this.sizeEach);
  }

  updateSizeEach(s: number) {
    this.sizeEach = s;
    this.sizeEachChange.emit(s);
  }
}

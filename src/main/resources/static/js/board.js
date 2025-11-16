document.addEventListener("DOMContentLoaded", () => {
	const board = document.getElementById("kanbanBoard");
	if (!board) return;

	const projectId = board.dataset.projectId;
	const assigneeFilter = document.getElementById("assigneeFilter");
	const keywordFilter = document.getElementById("keywordFilter");

	const modal = document.getElementById("taskModal");
	const modalClose = document.getElementById("modalClose");
	const taskForm = document.getElementById("taskForm");
	const taskIdInput = document.getElementById("taskId");
	const taskTitleInput = document.getElementById("taskTitle");
	const taskDescriptionInput = document.getElementById("taskDescription");
	const taskAssigneeSelect = document.getElementById("taskAssignee");
	const taskDueDateInput = document.getElementById("taskDueDate");
	const taskEstimateInput = document.getElementById("taskEstimate");
	const taskStatusSelect = document.getElementById("taskStatus");
	const taskSaveBtn = document.getElementById("taskSaveBtn");

	let draggingCard = null;
	let filterTimer = null;

	// ---- Drag & Drop ----
	board.querySelectorAll(".task-card").forEach(card => {
		card.addEventListener("dragstart", onDragStart);
		card.addEventListener("dragend", onDragEnd);
		card.addEventListener("click", onCardClick);
	});

	board.querySelectorAll(".kanban-column").forEach(col => {
		col.addEventListener("dragover", onDragOver);
		col.addEventListener("drop", onDrop);
	});

	function onDragStart(e) {
		draggingCard = e.currentTarget;
		draggingCard.classList.add("dragging");
		e.dataTransfer.effectAllowed = "move";
	}

	function onDragEnd() {
		if (draggingCard) {
			draggingCard.classList.remove("dragging");
			draggingCard = null;
		}
	}

	function onDragOver(e) {
		e.preventDefault();
		e.dataTransfer.dropEffect = "move";
	}

	function onDrop(e) {
		e.preventDefault();
		if (!draggingCard) return;

		const column = e.currentTarget;
		const newStatus = column.dataset.status;
		const taskId = draggingCard.dataset.taskId;

		// DOM反映先に移動
		column.querySelector(".kanban-column-body").appendChild(draggingCard);
		draggingCard.dataset.status = newStatus;

		// サーバ更新
		fetch(`/api/tasks/${taskId}/status`, {
			method: "PUT",
			headers: {
				"Content-Type": "application/json"
			},
			body: JSON.stringify({ status: newStatus })
		}).then(resp => {
			if (!resp.ok) {
				alert("ステータス更新に失敗しました");
			}
		}).catch(() => {
			alert("通信エラーが発生しました");
		});
	}

	// ---- カードクリックでモーダル表示 ----
	function onCardClick(e) {
		const card = e.currentTarget;
		const taskId = card.dataset.taskId;

		fetch(`/api/tasks/${taskId}`)
			.then(resp => resp.json())
			.then(data => {
				taskIdInput.value = data.id;
				taskTitleInput.value = data.title || "";
				taskDescriptionInput.value = data.description || "";
				taskAssigneeSelect.value = data.assigneeId || "";
				taskDueDateInput.value = data.dueDate || "";
				taskEstimateInput.value = data.estimateHours != null ? data.estimateHours : "";
				taskStatusSelect.value = data.status || "TODO";

				openModal();
			})
			.catch(() => {
				alert("タスク情報の取得に失敗しました");
			});
	}

	function openModal() {
		modal.classList.add("is-open");
	}

	function closeModal() {
		modal.classList.remove("is-open");
	}

	modalClose.addEventListener("click", closeModal);
	modal.addEventListener("click", e => {
		if (e.target === modal) {
			closeModal();
		}
	});

	// ---- モーダル保存（PUT /api/tasks/{id}） ----
	taskSaveBtn.addEventListener("click", () => {
		const id = taskIdInput.value;
		if (!id) return;

		const payload = {
			title: taskTitleInput.value,
			description: taskDescriptionInput.value,
			assigneeId: taskAssigneeSelect.value ? Number(taskAssigneeSelect.value) : null,
			dueDate: taskDueDateInput.value || null,
			estimateHours: taskEstimateInput.value ? Number(taskEstimateInput.value) : null,
			status: taskStatusSelect.value
		};

		fetch(`/api/tasks/${id}`, {
			method: "PUT",
			headers: {
				"Content-Type": "application/json"
			},
			body: JSON.stringify(payload)
		}).then(resp => {
			if (!resp.ok) {
				throw new Error("保存失敗");
			}
			return resp.json();
		}).then(() => {
			// 対応するカードを更新
			const card = board.querySelector(`.task-card[data-task-id="${id}"]`);
			if (card) {
				card.querySelector(".task-title").textContent = payload.title;
				card.dataset.status = payload.status;
				card.dataset.assigneeId = payload.assigneeId || "";
				card.dataset.title = payload.title || "";
				card.dataset.description = payload.description || "";

				if (payload.dueDate) {
					const meta = card.querySelector(".task-meta span:last-child");
					if (meta) meta.textContent = payload.dueDate;
				}
			}
			closeModal();
		}).catch(() => {
			alert("タスクの保存に失敗しました");
		});
	});

	// ---- フィルタ機能（担当者＋キーワード） ----
	function applyFilter() {
		const assigneeId = assigneeFilter.value;
		const keyword = keywordFilter.value.trim().toLowerCase();

		board.querySelectorAll(".task-card").forEach(card => {
			const cardAssigneeId = card.dataset.assigneeId || "";
			const title = (card.dataset.title || "").toLowerCase();
			const desc = (card.dataset.description || "").toLowerCase();

			let visible = true;

			if (assigneeId && cardAssigneeId !== assigneeId) {
				visible = false;
			}

			if (keyword && !(title.includes(keyword) || desc.includes(keyword))) {
				visible = false;
			}

			card.style.display = visible ? "" : "none";
		});
	}

	function debounceFilter() {
		if (filterTimer) {
			clearTimeout(filterTimer);
		}
		filterTimer = setTimeout(applyFilter, 300);
	}

	assigneeFilter.addEventListener("change", debounceFilter);
	keywordFilter.addEventListener("keyup", debounceFilter);
});
